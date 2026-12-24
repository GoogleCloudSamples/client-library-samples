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

# [START retail_v2beta_productservice_products_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ProductServiceClient()


def list_products(project_id: str, location_id: str) -> None:
    """List products from a catalog branch.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (must be 'global').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        "/catalogs/default_catalog/branches/0"
    )

    request = retail_v2beta.ListProductsRequest(
        parent=parent,
    )

    try:
        response = client.list_products(request=request)
        for product in response:
            print(f"Product name: {product.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProducts request failed for parent {parent} in project "
            f"{project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_products_list]