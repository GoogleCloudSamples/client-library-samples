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

# [START retail_v2alpha_productservice_set_inventory]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2

client = retail_v2alpha.ProductServiceClient()


def set_inventory(
    project_id: str,
    location_id: str,
    catalog_id: str,
    branch_id: str,
    product_id: str,
) -> None:
    """Updates product inventory information.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID. Retail service endpoints commonly use
          'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The Retail catalog branch ID, such as 'default_branch' or
          '0'.
        product_id: The product ID whose inventory is being updated.
    """
    inventory = retail_v2alpha.Product(
        name=(
            f"projects/{project_id}/locations/{location_id}/catalogs/"
            f"{catalog_id}/branches/{branch_id}/products/{product_id}"
        ),
        price_info=retail_v2alpha.PriceInfo(
            currency_code="USD",
            price=19.99,
            original_price=29.99,
        ),
    )
    set_mask = field_mask_pb2.FieldMask(paths=["price_info"])

    request = retail_v2alpha.SetInventoryRequest(
        inventory=inventory,
        set_mask=set_mask,
    )

    try:
        operation = client.set_inventory(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as e:
            # SetInventory operations can complete without populating the response field.
            if "neither response nor error set" not in str(e):
                raise
        print(f"Inventory set successfully for product: {product_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the product exists and the product ID is"
            f" correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetInventory request failed for product {product_id} in"
            f" project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2alpha_productservice_set_inventory]