# Phan tich bai 4

| Tieu chi | `@RestControllerAdvice` | `@AfterThrowing` |
| --- | --- | --- |
| Pham vi hoat dong | Tang Web/MVC, bat exception khi request di qua Controller | Tang AOP, co the bat exception o Service/Repository theo pointcut |
| Doi cau truc JSON tra ve | Rat phu hop, co the tra `ResponseEntity` va body JSON chuan | Khong phu hop de doi HTTP response vi khong nam o tang Web |
| Ghi log ngam | Co the log, nhung de tron trach nhiem xu ly HTTP voi audit noi bo | Rat phu hop, ghi log tap trung ma khong lam rac Service |
| Muc tieu chinh | Chuan hoa phan hoi API cho client | Theo doi/audit loi noi bo |

Lua chon:

- Dung `@RestControllerAdvice` de tao HTTP Response JSON, vi no nam dung tang Web va kiem soat duoc status code/body.
- Dung `@AfterThrowing` de audit log bi mat o tang Service, vi no bat loi ngam theo pointcut va khong lam lo stack trace ra ngoai API.

Source code trong bai nay ket hop ca hai: Service nem `ResourceNotFoundException`, Aspect ghi log noi bo khi loi phat sinh, con GlobalExceptionHandler tra JSON `{ "status": 404, "message": "Khong tim thay" }` cho client.
