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

# [START retail_v2alpha_productservice_add_fulfillment_places]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def add_fulfillment_places(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Adds fulfillment places to a Retail product.

    Args:
        product_id: The ID of the Retail product.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (must be 'global' for Retail API).
    """
    client = retail_v2alpha.ProductServiceClient()

    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"default_catalog/branches/default_branch/products/{product_id}"
    )
    place_ids = ["store1", "store2"]
    type = "pickup-in-store"

    request = retail_v2alpha.AddFulfillmentPlacesRequest(
        product=product,
        type_=type,
        place_ids=place_ids,
    )

    try:
        operation = client.add_fulfillment_places(request=request)
        try:
            operation.result()
        except google.api_core.exceptions.GoogleAPICallError as exc:
            # The Retail API returns an empty response payload for AddFulfillmentPlaces,
            # which causes the long-running operation poller to raise an unexpected state
            # error despite the operation completing successfully without errors.
            if "neither response nor error set" not in str(exc):
                raise
        print(f"Added fulfillment places to product: {product}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product exists and the product ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddFulfillmentPlaces request failed for product {product_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_productservice_add_fulfillment_places]