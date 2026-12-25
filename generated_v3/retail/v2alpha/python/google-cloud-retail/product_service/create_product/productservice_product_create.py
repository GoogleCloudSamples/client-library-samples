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

# [START retail_v2alpha_productservice_product_create]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ProductServiceClient()


def create_product(project_id: str, product_id: str, location_id: str) -> None:
    """Use the create_product method

    Args:
        project_id: The Google Cloud project ID.
        product_id: The caller-chosen identifier for the Product to create. Must
          be unique within the parent branch and contain at most 128 characters.
        location_id: The Google Cloud location ID (typically 'global').
    """
    product = retail_v2alpha.Product(
        title="Example Product Title",
        type_=retail_v2alpha.Product.Type.PRIMARY,
        categories=["Apparel > Shoes"],
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        "/catalogs/default_catalog/branches/default_branch"
    )

    try:
        response = client.create_product(
            parent=parent,
            product=product,
            product_id=product_id,
        )
        print(f"Created product: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the product ID is unique or update the existing product: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateProduct request failed for product {product_id} in project {project_id} (location {location_id}): {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_product_create]