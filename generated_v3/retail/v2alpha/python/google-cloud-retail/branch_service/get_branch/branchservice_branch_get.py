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

# [START retail_v2alpha_branchservice_branch_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.BranchServiceClient()


def get_branch(
    project_id: str, location_id: str, catalog_id: str, branch_id: str
) -> None:
    """Retrieves a specific branch from a Retail catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Retail location, typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The Retail branch ID, such as '0', '1', '2', or 'default_branch'.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/branches/{branch_id}"
    )

    request = retail_v2alpha.GetBranchRequest(name=name)

    try:
        response = client.get_branch(request=request)
        print(f"Retrieved branch: {response.name}")
        print(f"Branch display name: {response.display_name}")
        print(f"Is default branch: {response.is_default}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetBranch request failed for branch {branch_id} in "
            f"catalog {catalog_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_branchservice_branch_get]