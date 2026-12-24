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

# [START retail_v2beta_productservice_product_delete]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ProductServiceClient()


def delete_product(product_id: str, project_id: str, location_id: str) -> None:
    """Use the delete_product method

    Args:
        product_id: The caller-assigned ID of the product to delete.
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog, typically 'global'.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/default_catalog"
        f"/branches/default_branch/products/{product_id}"
    )

    try:
        client.delete_product(name=name)
        print(f"Deleted product: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteProduct request failed for product {product_id} at "
            f"location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_product_delete]