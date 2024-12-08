import { Role } from './role.model';

export class User {
  private _id: string;
  public _userName: string;
  private _password: string;
  private _email: string;
  private _roles: Role[];

  constructor(
    id: string,
    userName: string,
    password: string,
    email: string,
    roles: Role[]
  ) {
    this._id = id;
    this._userName = userName;
    this._password = password;
    this._email = email;
    this._roles = roles;
  }

  // Getters and setters
  get id(): string {
    return this._id;
  }

  set id(value: string) {
    this._id = value;
  }

  get userName(): string {
    return this._userName;
  }

  set userName(value: string) {
    this._userName = value;
  }

  get password(): string {
    return this._password;
  }

  set password(value: string) {
    this._password = value;
  }

  get email(): string {
    return this._email;
  }

  set email(value: string) {
    this._email = value;
  }

  get roles(): Role[] {
    return this._roles;
  }

  set roles(value: Role[]) {
    this._roles = value;
  }
}
