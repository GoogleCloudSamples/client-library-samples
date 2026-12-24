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

# [START retail_v2_productservice_product_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ProductServiceClient()


def get_product(
    product_id: str,
    project_id: str,
    location_id: str,
    catalog_id: str,
    branch_id: str,
) -> None:
    """Use the get_product method

    Args:
        product_id: The ID of the product to retrieve.
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        catalog_id: The catalog ID, typically 'default_catalog'.
        branch_id: The branch ID, such as 'default_branch' or '0'.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
        f"branches/{branch_id}/products/{product_id}"
    )

    request = retail_v2.GetProductRequest(name=name)

    try:
        response = client.get_product(request=request)
        print(f"Product name: {response.name}")
        print(f"Product title: {response.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetProduct request failed for product {product_id} in "
            f"project {project_id}, location {location_id}, catalog {catalog_id}, "
            f"branch {branch_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2_productservice_product_get]