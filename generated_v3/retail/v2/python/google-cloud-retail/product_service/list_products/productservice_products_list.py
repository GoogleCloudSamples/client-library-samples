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

# [START retail_v2_productservice_products_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ProductServiceClient()


def list_products(project_id: str, location_id: str, branch_id: str) -> None:
    """List products in a catalog branch.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID for the Retail service (typically 'global').
        branch_id: ID of the branch (for example, '0' or 'default_branch').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/default_catalog/branches/{branch_id}"
    )

    request = retail_v2.ListProductsRequest(parent=parent)

    try:
        response = client.list_products(request=request)
        for product in response:
            print(f"Product ID: {product.id}")
            print(f"Product title: {product.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and branch exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProducts request failed for branch {branch_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_productservice_products_list]