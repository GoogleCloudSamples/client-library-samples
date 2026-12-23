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

# [START retail_v2_productservice_set_inventory]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2
from google.protobuf import field_mask_pb2


def set_inventory(
    project_id: str,
    location_id: str,
    catalog_id: str,
    branch_id: str,
    product_id: str,
) -> None:
    """Set inventory for an existing product.

    Args:
        project_id: Google Cloud project ID.
        location_id: Retail location, typically 'global'.
        catalog_id: Retail catalog ID, typically 'default_catalog'.
        branch_id: Retail branch ID, typically 'default_branch' or '0'.
        product_id: Product ID of an existing product.
    """
    client = retail_v2.ProductServiceClient()

    inventory = retail_v2.Product(
        name=(
            f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
            f"branches/{branch_id}/products/{product_id}"
        ),
        availability=retail_v2.Product.Availability.IN_STOCK,
    )
    set_mask = field_mask_pb2.FieldMask(paths=["availability"])

    request = retail_v2.SetInventoryRequest(
        inventory=inventory,
        set_mask=set_mask,
    )

    try:
        operation = client.set_inventory(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as e:
            # Retail SetInventory long-running operations return an empty response,
            # which can cause the client library to report an unset response state.
            if "neither response nor error set" not in str(e):
                raise
        print(f"Set inventory completed for product: {inventory.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product exists and the product ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetInventory request failed for product {product_id} in project "
            f"{project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_productservice_set_inventory]