import { apiRoutes } from "@/models/routes/routes.model";
import { serverClient } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import { NextRequest, NextResponse } from "next/server";

export async function GET(
  req: NextRequest,
  { params }: { params: Promise<{ id: string }> }
) {
  try {
    const cookieList = await cookies(); // pas besoin de `await`
    const token = req.headers.get("Authorization");
    const id = (await params).id;
    const route = apiRoutes.members.base + "/" + id;

    let data = {};

    if (token) {
      cookieList.set("JTS", token, {
        expires: new Date(Date.now() + ms("30m")),
      });

      data = (
        await serverClient.get(route, {
          headers: { Authorization: `Bearer ${token}` },
        })
      ).data;
    }

    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
}
