const path = require('path');
const fs = require('fs');
const babelParser = require('@babel/parser'); // 需要安装：npm install @babel/parser

/**
 * 获取 views 文件夹下的所有文件
 * @param {string} dirPath 目录路径
 * @returns {Array} 文件路径数组
 */
function getFiles(dirPath) {
  let files = [];
  const items = fs.readdirSync(dirPath);
  items.forEach(item => {
    const fullPath = path.join(dirPath, item);
    const stats = fs.statSync(fullPath);

    if (stats.isDirectory()) {
      files = files.concat(getFiles(fullPath)); // 递归获取子目录文件
    } else if (stats.isFile() && fullPath.endsWith('.vue')) {
      files.push(fullPath);
    }
  });
  return files;
}

/**
 * 解析文件中的 export default 对象
 * @param {string} filePath 文件路径
 * @returns {Object} 路由元信息
 */
function parseFileMeta(filePath) {
  const content = fs.readFileSync(filePath, 'utf-8');

  try {
    const ast = babelParser.parse(content, {
      sourceType: 'module',
      plugins: ['vue'],
    });

    const defaultExport = ast.program.body.find(node =>
      node.type === 'ExportDefaultDeclaration'
    );

    if (defaultExport) {
      const properties = defaultExport.declaration.properties;
      const meta = {};
      properties.forEach(prop => {
        if (prop.key && prop.key.name) {
          meta[prop.key.name] = prop.value.value;
        }
      });
      return meta;
    }
  } catch (err) {
    console.error(`Failed to parse file: ${filePath}`, err);
  }

  return {};
}

/**
 * 生成路由配置
 */
function generateRoutes() {
  const viewsDir = path.join(__dirname, 'src', 'views');
  const files = getFiles(viewsDir);

  const routes = files.map(file => {
    const relativePath = path.relative(viewsDir, file).replace(/\\/g, '/');
    const routePath = '/' + relativePath.replace(/\.vue$/, '');
    const meta = parseFileMeta(file);

    return {
      path: routePath === '/index' ? '/' : routePath, // 特殊处理 index.vue
      component: `() => import('@/views/${relativePath}')`,
      name: meta.name || null,
      hidden: meta.hidden || false,
      meta: {
        title: meta.title || ''
      },
    };
  });

  const routesString = `
export default [
    ${routes
    .map(
      route => `{
        path: '${route.path}',
        component: ${route.component},
        name: '${route.name}',
        hidden: '${route.hidden}',
        meta: ${JSON.stringify(route.meta)}
    }`
    )
    .join(',\n    ')}
];
`;

  const outputPath = path.join(__dirname, 'src', 'router', 'auto-routes.js');
  fs.writeFileSync(outputPath, routesString, 'utf-8');
  console.log('Routes generated successfully!');
}

generateRoutes();
