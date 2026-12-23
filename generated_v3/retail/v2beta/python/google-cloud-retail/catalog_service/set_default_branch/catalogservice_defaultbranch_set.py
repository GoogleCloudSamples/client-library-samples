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

# [START retail_v2beta_catalogservice_set_default_branch]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def set_default_branch(
    project_id: str, location_id: str, catalog_id: str, branch_id: str
) -> None:
    """Sets the default branch for a catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog, typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The final component of the branch resource name to set as
          default. Must be one of '0', '1', or '2'.
    """
    client = retail_v2beta.CatalogServiceClient()

    catalog_path = client.catalog_path(project_id, location_id, catalog_id)

    request = retail_v2beta.SetDefaultBranchRequest(
        catalog=catalog_path,
        branch_id=branch_id,
    )

    try:
        client.set_default_branch(request=request)
        print(f"Default branch set to: {branch_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog and branch exist and the IDs are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: SetDefaultBranch request failed for branch {branch_id} in catalog {catalog_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )


# [END retail_v2beta_catalogservice_set_default_branch]