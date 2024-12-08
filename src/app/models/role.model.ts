export class Role {
  constructor(
    public roleID: number,
    public roleName: string,
    public roleDescription: string,
    public permissions: string[]
  ) {}
}
