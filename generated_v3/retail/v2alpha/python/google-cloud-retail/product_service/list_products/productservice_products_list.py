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

# [START retail_v2alpha_productservice_products_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ProductServiceClient()


def list_products(project_id: str, location_id: str) -> None:
    """List products in a retail catalog branch.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the Retail service. Retail requires 'global'.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        "catalogs/default_catalog/branches/0"
    )

    request = retail_v2alpha.ListProductsRequest(
        parent=parent,
    )

    try:
        response = client.list_products(request=request)
        for product in response:
            print(f"Product name: {product.name}")
            print(f"Product title: {product.title}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog branch exists and the resource path is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListProducts request failed for parent {parent} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_products_list]