export class ResponseApiModel<T> {
  code: number = 0;
  message: string = '';
  data: T | null = null;
}