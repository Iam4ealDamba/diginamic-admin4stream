// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const DELETE = async (req: NextRequest) => {
  try {
    console.log(req.nextUrl.searchParams.get("id"));

    const id = req.nextUrl.searchParams.get("id");
    const route = apiRoutes.movies.base + "/" + id;
    const data = (await customAxios.delete(route)).data;
    console.log(data);

    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
