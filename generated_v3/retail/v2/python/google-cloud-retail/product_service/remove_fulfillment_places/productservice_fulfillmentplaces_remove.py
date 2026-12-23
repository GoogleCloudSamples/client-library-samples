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

# [START retail_v2_productservice_remove_fulfillment_places]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2


def remove_fulfillment_places(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Removes fulfillment places from a Retail product.

    Args:
        product_id: The ID of the Retail Product.
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the Retail catalog, such as
          'global'.
    """
    client = retail_v2.ProductServiceClient()

    type = "pickup-in-store"
    place_ids = ["store0"]
    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/default_catalog"
        f"/branches/default_branch/products/{product_id}"
    )

    request = retail_v2.RemoveFulfillmentPlacesRequest(
        product=product,
        type_=type,
        place_ids=place_ids,
    )

    try:
        operation = client.remove_fulfillment_places(request=request)
        print(
            f"Removed fulfillment places from {product}: "
            f"{operation.operation.name}"
        )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the product exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: RemoveFulfillmentPlaces failed for product {product_id} "
            f"in location {location_id} of project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_productservice_remove_fulfillment_places]