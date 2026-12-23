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

# [START retail_v2alpha_productservice_purge_products]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ProductServiceClient()


def purge_products(project_id: str, catalog_id: str, location_id: str, branch_id: str) -> None:
    """Use the purge_products method

    Args:
        project_id: The Google Cloud project ID.
        catalog_id: The catalog ID, such as 'default_catalog'.
        location_id: The Google Cloud location (for example, 'global').
        branch_id: The branch ID, such as 'default_branch' or '0'.
    """
    filter = "*"
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/branches/{branch_id}"
    force = True

    request = retail_v2alpha.PurgeProductsRequest(
        parent=parent,
        filter=filter,
        force=force,
    )

    try:
        operation = client.purge_products(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Purged {response.purge_count} products.")
    except google.api_core.exceptions.NotFound as e:
        print(f"Error: Verify that the parent branch resource exists: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: PurgeProducts failed for branch {branch_id} in catalog {catalog_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_purge_products]