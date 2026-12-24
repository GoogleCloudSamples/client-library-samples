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

# [START retail_v2beta_catalogservice_defaultbranch_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.CatalogServiceClient()


def get_default_branch(project_id: str, location_id: str, catalog_id: str) -> None:
    """Use the get_default_branch method to retrieve the default branch of a catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog, typically 'global'.
        catalog_id: The catalog identifier, such as 'default_catalog'.
    """
    catalog_path = client.catalog_path(project_id, location_id, catalog_id)
    request = retail_v2beta.GetDefaultBranchRequest(catalog=catalog_path)

    try:
        response = client.get_default_branch(request=request)
        print(f"Default branch: {response.branch}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the catalog exists and identifiers are valid: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetDefaultBranch operation failed for catalog '{catalog_id}' "
            f"in location '{location_id}' and project '{project_id}': {exc}",
            file=sys.stderr,
        )


# [END retail_v2beta_catalogservice_defaultbranch_get]