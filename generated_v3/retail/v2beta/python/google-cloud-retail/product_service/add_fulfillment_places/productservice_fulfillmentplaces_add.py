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

# [START retail_v2beta_productservice_add_fulfillment_places]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta


def add_fulfillment_places(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Adds fulfillment places to a product.

    Args:
        product_id: The ID of the Retail Product.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (must be 'global').
    """
    client = retail_v2beta.ProductServiceClient()

    type = "pickup-in-store"
    product = (
        f"projects/{project_id}/locations/{location_id}"
        f"/catalogs/default_catalog/branches/default_branch/products/{product_id}"
    )
    place_ids = ["store0", "store1"]

    request = retail_v2beta.AddFulfillmentPlacesRequest(
        product=product,
        type_=type,
        place_ids=place_ids,
    )

    try:
        operation = client.add_fulfillment_places(request=request)
        print(f"Added fulfillment places to product: {product}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddFulfillmentPlaces request failed for product {product_id} "
            f"at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_add_fulfillment_places]