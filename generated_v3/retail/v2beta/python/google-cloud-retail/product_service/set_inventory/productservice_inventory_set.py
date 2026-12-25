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

# [START retail_v2beta_productservice_set_inventory]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta
from google.protobuf import field_mask_pb2


def set_inventory(
    project_id: str,
    location_id: str,
    catalog_id: str,
    branch_id: str,
    product_id: str,
) -> None:
    """Sets the inventory information for a product.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The branch ID, typically '0' or 'default_branch'.
        product_id: The ID of the product whose inventory is being updated.
    """
    client = retail_v2beta.ProductServiceClient()

    product_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/branches/{branch_id}/products/{product_id}"
    )

    inventory = retail_v2beta.Product(
        name=product_name,
        price_info=retail_v2beta.PriceInfo(
            currency_code="USD",
            price=29.99,
            original_price=39.99,
        ),
    )
    set_mask = field_mask_pb2.FieldMask(paths=["price_info"])

    request = retail_v2beta.SetInventoryRequest(
        inventory=inventory,
        set_mask=set_mask,
    )

    try:
        operation = client.set_inventory(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as exc:
            # SetInventory operations may complete successfully without populating
            # a response payload, which google-api-core interprets as an unset state.
            if "neither response nor error set" not in str(exc):
                raise
        print(f"Set inventory completed for product: {product_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the product and branch exist and the IDs are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: SetInventory request failed for product {product_id} in branch {branch_id}, catalog {catalog_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_set_inventory]