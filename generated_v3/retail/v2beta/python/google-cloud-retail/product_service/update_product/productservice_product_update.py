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

# [START retail_v2beta_productservice_product_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta
from google.protobuf import field_mask_pb2

client = retail_v2beta.ProductServiceClient()


def update_product(
    project_id: str,
    location_id: str,
    catalog_id: str,
    branch_id: str,
    product_id: str,
) -> None:
    """Use the update_product method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location for the Retail catalog, typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The Retail branch ID, typically 'default_branch' or '0'.
        product_id: The Retail product ID to update.
    """
    product_name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
        f"branches/{branch_id}/products/{product_id}"
    )
    product = retail_v2beta.Product(
        name=product_name,
        description="Updated product description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_product(
            product=product,
            update_mask=update_mask,
        )
        print(f"Updated product: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Verify that the product exists and the identifiers are correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateProduct request failed for product {product_id} in "
            f"branch {branch_id}, catalog {catalog_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_product_update]