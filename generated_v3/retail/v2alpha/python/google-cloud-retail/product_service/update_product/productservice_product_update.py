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

# [START retail_v2alpha_productservice_product_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2

client = retail_v2alpha.ProductServiceClient()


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
        location_id: The Google Cloud location ID. For Retail API, this is typically 'global'.
        catalog_id: The Retail catalog ID, typically 'default_catalog'.
        branch_id: The catalog branch ID, such as '0' or 'default_branch'.
        product_id: The product ID of the product to update.
    """
    product_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/branches/{branch_id}/products/{product_id}"
    )

    product = retail_v2alpha.Product(
        name=product_name,
        title="Updated Product Title",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["title"])

    try:
        response = client.update_product(
            product=product,
            update_mask=update_mask,
        )
        print(f"Updated product: {response.name}")
        print(f"Product title: {response.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the product exists and the ID is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateProduct request failed for product {product_id} "
            f"in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_product_update]