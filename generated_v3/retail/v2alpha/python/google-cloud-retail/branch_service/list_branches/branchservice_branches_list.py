# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START retail_v2alpha_branchservice_branches_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def list_branches(project_id: str, location_id: str, catalog_id: str) -> None:
    """List branches associated with a catalog.

    Args:
        project_id: The Google Cloud project ID where the Retail catalog is hosted.
        location_id: The geographic location of the catalog, such as 'global'.
        catalog_id: The Retail catalog ID, such as 'default_catalog'.
    """
    client = retail_v2alpha.BranchServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2alpha.ListBranchesRequest(parent=parent)

    try:
        response = client.list_branches(request=request)
        for branch in response.branches:
            print(f"Branch name: {branch.name}")
            print(f"Display name: {branch.display_name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListBranches request failed for catalog {catalog_id} in"
            f" project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_branchservice_branches_list]