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

# [START retail_v2alpha_catalogservice_set_default_branch]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.CatalogServiceClient()


def set_default_branch(
    project_id: str, location_id: str, catalog_id: str, branch_id: str
) -> None:
    """Use the set_default_branch method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location for the catalog. For Retail API, this is typically 'global'.
        catalog_id: The catalog ID, typically 'default_catalog'.
        branch_id: The branch ID to set as default. Must be one of '0', '1', or '2'.
    """
    catalog = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    )

    request = retail_v2alpha.SetDefaultBranchRequest(
        catalog=catalog,
        branch_id=branch_id,
    )

    try:
        client.set_default_branch(request=request)
        print(f"Set default branch '{branch_id}' for catalog: {catalog}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and branch exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify the branch ID is one of '0', '1', or '2' and has sufficient active products: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetDefaultBranch request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_set_default_branch]