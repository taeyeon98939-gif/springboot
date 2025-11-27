export function isAuth(tableName, key) {
  let role = localStorage.getItem("UserTableName");
  let menus = [{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-album","buttons":["新增","查看","修改","删除","男女比例","导出"],"menu":"用户","menuJump":"列表","tableName":"yonghu"}],"menu":"用户管理"},{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["新增","查看","修改","删除","男女比例","导出"],"menu":"维修工","menuJump":"列表","tableName":"weixiugong"}],"menu":"维修工管理"},{"child":[{"appFrontIcon":"cuIcon-brand","buttons":["新增","查看","修改","删除"],"menu":"报修类型","menuJump":"列表","tableName":"baoxiuleixing"}],"menu":"报修类型管理"},{"child":[{"appFrontIcon":"cuIcon-camera","buttons":["查看","删除","报修分配","审核"],"menu":"用户报修","menuJump":"列表","tableName":"yonghubaoxiu"}],"menu":"用户报修管理"},{"child":[{"appFrontIcon":"cuIcon-send","buttons":["查看","删除"],"menu":"报修分配","menuJump":"列表","tableName":"baoxiufenpei"}],"menu":"报修分配管理"},{"child":[{"appFrontIcon":"cuIcon-clothes","buttons":["删除","查看"],"menu":"维修信息","menuJump":"列表","tableName":"weixiuxinxi"}],"menu":"维修信息管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["查看","删除"],"menu":"评价反馈","menuJump":"列表","tableName":"pingjiafankui"}],"menu":"评价反馈管理"},{"child":[{"appFrontIcon":"cuIcon-qrcode","buttons":["新增","查看","修改","删除"],"menu":"耗材信息","menuJump":"列表","tableName":"haocaixinxi"}],"menu":"耗材信息管理"},{"child":[{"appFrontIcon":"cuIcon-attentionfavor","buttons":["查看","删除","导出"],"menu":"耗材使用记录","menuJump":"列表","tableName":"haocaishiyongjilu"}],"menu":"耗材使用记录管理"},{"child":[{"appFrontIcon":"cuIcon-form","buttons":["新增","查看","修改","删除"],"menu":"通知公告","menuJump":"列表","tableName":"tongzhigonggao"}],"menu":"通知公告管理"},{"child":[{"appFrontIcon":"cuIcon-time","buttons":["新增","查看","修改","删除"],"menu":"轮播图管理","tableName":"config"},{"appFrontIcon":"cuIcon-news","buttons":["新增","查看","修改","删除"],"menu":"校园信息","tableName":"news"},{"appFrontIcon":"cuIcon-present","buttons":["查看","修改"],"menu":"关于我们","tableName":"aboutus"},{"appFrontIcon":"cuIcon-brand","buttons":["查看","修改"],"menu":"系统简介","tableName":"systemintro"}],"menu":"系统管理"}],"frontMenu":[],"hasBackLogin":"是","hasBackRegister":"否","hasFrontLogin":"否","hasFrontRegister":"否","roleName":"管理员","tableName":"users"},{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-camera","buttons":["新增","查看","修改","删除"],"menu":"用户报修","menuJump":"列表","tableName":"yonghubaoxiu"}],"menu":"用户报修管理"},{"child":[{"appFrontIcon":"cuIcon-send","buttons":["查看"],"menu":"报修分配","menuJump":"列表","tableName":"baoxiufenpei"}],"menu":"报修分配管理"},{"child":[{"appFrontIcon":"cuIcon-clothes","buttons":["查看","审核","评价反馈"],"menu":"维修信息","menuJump":"列表","tableName":"weixiuxinxi"}],"menu":"维修信息管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["查看","修改","删除"],"menu":"评价反馈","menuJump":"列表","tableName":"pingjiafankui"}],"menu":"评价反馈管理"}],"frontMenu":[],"hasBackLogin":"否","hasBackRegister":"否","hasFrontLogin":"是","hasFrontRegister":"否","roleName":"用户","tableName":"yonghu"},{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-send","buttons":["查看","开始维修","信息提交"],"menu":"报修分配","menuJump":"列表","tableName":"baoxiufenpei"}],"menu":"报修分配管理"},{"child":[{"appFrontIcon":"cuIcon-clothes","buttons":["查看","修改","删除"],"menu":"维修信息","menuJump":"列表","tableName":"weixiuxinxi"}],"menu":"维修信息管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["查看"],"menu":"评价反馈","menuJump":"列表","tableName":"pingjiafankui"}],"menu":"评价反馈管理"},{"child":[{"appFrontIcon":"cuIcon-qrcode","buttons":["查看"],"menu":"耗材信息","menuJump":"列表","tableName":"haocaixinxi"}],"menu":"耗材信息管理"},{"child":[{"appFrontIcon":"cuIcon-attentionfavor","buttons":["新增","查看","修改","删除","导出"],"menu":"耗材使用记录","menuJump":"列表","tableName":"haocaishiyongjilu"}],"menu":"耗材使用记录管理"}],"frontMenu":[],"hasBackLogin":"否","hasBackRegister":"否","hasFrontLogin":"是","hasFrontRegister":"否","roleName":"维修工","tableName":"weixiugong"}];
  for(let i=0;i<menus.length;i++){
    if(menus[i].tableName==role){
      for(let j=0;j<menus[i].frontMenu.length;j++){
          for(let k=0;k<menus[i].frontMenu[j].child.length;k++){
            if(tableName==menus[i].frontMenu[j].child[k].tableName){
              let buttons = menus[i].frontMenu[j].child[k].buttons.join(',');
              return buttons.indexOf(key) !== -1 || false
            }
          }
      }
    }
  }
  return false;
}

/**
 *  * 获取当前时间（yyyy-MM-dd hh:mm:ss）
 *   */
export function getCurDateTime() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate(),
    hour = currentTime.getHours(),
    minute = currentTime.getMinutes(),
    second = currentTime.getSeconds();
    return year + "-" + month + "-" + day + " " +hour +":" +minute+":"+second;
}

/**
 *  * 获取当前日期（yyyy-MM-dd）
 *   */
export function getCurDate() {
    let currentTime = new Date(),
    year = currentTime.getFullYear(),
    month = currentTime.getMonth() + 1 < 10 ? '0' + (currentTime.getMonth() + 1) : currentTime.getMonth() + 1,
    day = currentTime.getDate() < 10 ? '0' + currentTime.getDate() : currentTime.getDate();
    return year + "-" + month + "-" + day;
}
