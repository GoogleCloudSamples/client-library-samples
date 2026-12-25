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

# [START retail_v2_productservice_remove_local_inventories]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2


def remove_local_inventories(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Removes local inventories from a product.

    Args:
        product_id: The ID of the Product.
        project_id: The Google Cloud project ID.
        location_id: The location ID for the Retail service, which must be 'global'.
    """
    client = retail_v2.ProductServiceClient()

    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"default_catalog/branches/default_branch/products/{product_id}"
    )
    place_ids = ["store1", "store2"]

    request = retail_v2.RemoveLocalInventoriesRequest(
        product=product,
        place_ids=place_ids,
    )

    try:
        operation = client.remove_local_inventories(request=request)
        operation.result()
        print(f"Removed local inventories from product: {product}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        # The Retail API returns an empty response payload on success, which can
        # cause google-api-core polling to report neither response nor error set.
        if "neither response nor error set" in str(e):
            print(f"Removed local inventories from product: {product}")
        else:
            print(
                f"Error: RemoveLocalInventories request failed for product {product_id} "
                f"in project {project_id} and location {location_id}: {e}",
                file=sys.stderr,
            )
# [END retail_v2_productservice_remove_local_inventories]