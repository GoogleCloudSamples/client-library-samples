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

# [START retail_v2alpha_productservice_add_local_inventories]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def add_local_inventories(product_id: str, project_id: str, location_id: str) -> None:
    """Add local inventory information to an existing product.

    Args:
        product_id: The resource ID of the target Retail Product.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the catalog. Typically 'global'.
    """
    client = retail_v2alpha.ProductServiceClient()

    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"default_catalog/branches/default_branch/products/{product_id}"
    )
    local_inventories = [
        retail_v2alpha.LocalInventory(
            place_id="store1",
            availability=retail_v2alpha.LocalInventory.Availability.IN_STOCK,
            price_info=retail_v2alpha.PriceInfo(
                currency_code="USD",
                price=19.99,
                original_price=24.99,
            ),
            fulfillment_types=["pickup-in-store"],
        )
    ]

    request = retail_v2alpha.AddLocalInventoriesRequest(
        product=product,
        local_inventories=local_inventories,
    )

    try:
        operation = client.add_local_inventories(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as e:
            # AddLocalInventories LRO completes with an empty response payload,
            # which google-api-core flags when neither response nor error is set.
            if "neither response nor error set" not in str(e):
                raise
        print(f"Added local inventories to product: {product}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the product and catalog branch exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddLocalInventories request failed for product {product_id} "
            f"in project {project_id} (location {location_id}): {e}",
            file=sys.stderr,
        )


# [END retail_v2alpha_productservice_add_local_inventories]