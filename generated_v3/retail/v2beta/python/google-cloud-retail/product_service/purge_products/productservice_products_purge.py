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

# [START retail_v2beta_productservice_purge_products]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ProductServiceClient()


def purge_products(
    project_id: str, catalog_id: str, location_id: str, branch_id: str
) -> None:
    """Purge products from a catalog branch.

    Args:
        project_id: The Google Cloud project ID.
        catalog_id: The Retail catalog ID (typically 'default_catalog').
        location_id: The Google Cloud location ID.
        branch_id: The branch ID under the catalog (typically '0' or 'default_branch').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
        f"/branches/{branch_id}"
    )
    filter = "*"
    force = True

    request = retail_v2beta.PurgeProductsRequest(
        parent=parent,
        filter=filter,
        force=force,
    )

    try:
        operation = client.purge_products(request=request)
        print(f"Triggered purge operation: {operation.operation.name}")
        response = operation.result()
        print(f"Purge operation finished. Purge count: {response.purge_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and branch exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: PurgeProducts operation failed for branch {branch_id} in location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_purge_products]