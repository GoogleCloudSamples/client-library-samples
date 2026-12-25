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

# [START retail_v2alpha_productservice_remove_fulfillment_places]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ProductServiceClient()


def remove_fulfillment_places(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Removes fulfillment places from an existing product.

    Args:
        product_id: The caller-chosen ID of the existing Product.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location. For the Retail API,
          this is typically 'global'.
    """
    place_ids = ["store1"]
    type = "pickup-in-store"
    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/default_catalog"
        f"/branches/default_branch/products/{product_id}"
    )

    try:
        request = retail_v2alpha.RemoveFulfillmentPlacesRequest(
            product=product,
            type=type,
            place_ids=place_ids,
        )
        operation = client.remove_fulfillment_places(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as e:
            # The Retail API does not populate the response field upon successful completion.
            if "neither response nor error set" not in str(e):
                raise
        print(f"Removed fulfillment places from product: {product}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the product exists and the product ID, project"
            f" ID, and location are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: RemoveFulfillmentPlaces request failed for product"
            f" {product_id} at location {location_id} in project {project_id}:"
            f" {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_remove_fulfillment_places]