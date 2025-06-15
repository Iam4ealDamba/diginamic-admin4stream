// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const route = apiRoutes.movies.search;
    const body = await req.json();
    const data = (
      await customAxios.post(route, {
        query: body.query,
        genreToFilter: body.genreToFilter,
        limit: body.limit,
        offset: body.offset,
      })
    ).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
