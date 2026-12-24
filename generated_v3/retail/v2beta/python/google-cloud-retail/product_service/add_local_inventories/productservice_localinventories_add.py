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

# [START retail_v2beta_productservice_add_local_inventories]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def add_local_inventories(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Add local inventories to a product.

    Args:
        product_id: The ID of the existing Product receiving local inventories.
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
    """
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-retail.googleapis.com"}
        client = retail_v2beta.ProductServiceClient(client_options=client_options)
    else:
        client = retail_v2beta.ProductServiceClient()

    local_inventories = [
        retail_v2beta.LocalInventory(
            place_id="store1",
            price_info=retail_v2beta.PriceInfo(
                price=19.99,
                original_price=24.99,
                currency_code="USD",
            ),
            fulfillment_types=["pickup-in-store"],
        )
    ]
    product = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/default_catalog/branches/default_branch/products/{product_id}"
    )

    request = retail_v2beta.AddLocalInventoriesRequest(
        product=product,
        local_inventories=local_inventories,
    )

    try:
        operation = client.add_local_inventories(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as exc:
            # AddLocalInventoriesResponse is an empty proto message; handle
            # the case where the completed operation does not populate response.
            if "neither response nor error set" not in str(exc) or not operation.done():
                raise
        print(f"Added local inventories to product: {product}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: AddLocalInventories request failed for product {product_id} "
            f"in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_add_local_inventories]