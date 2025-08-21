export default class ResponseModel<T> {
  code: number;
  message: string;
  data: T;

  constructor(code: number, message: string, data: T) {
    this.code = code;
    this.message = message;
    this.data = data;
  }

  // ------------------
  // Getter
  // ------------------

  public getCode() {
    return this.code.toString();
  }

  public getMessage() {
    return this.message;
  }
  public getData() {
    return this.data;
  }
  // ------------------
  // Setter
  // ------------------
  public setCode(code: number) {
    this.code = code;
  }
  public setMessage(message: string) {
    this.message = message;
  }
  public setData(data: T) {
    this.data = data;
  }

  public toString() {
    let json = {
      code: 0,
      message: "",
      data: {} as T,
    };
    json.code = this.code;
    json.message = this.message;
    json.data = this.data;

    return json.toString();
  }
}
