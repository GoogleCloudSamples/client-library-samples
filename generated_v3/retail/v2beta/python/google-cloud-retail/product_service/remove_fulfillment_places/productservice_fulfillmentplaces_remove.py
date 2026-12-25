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

# [START retail_v2beta_productservice_remove_fulfillment_places]
import sys
import time

import google.api_core.exceptions
from google.cloud import retail_v2beta


def remove_fulfillment_places(
    product_id: str, project_id: str, location_id: str
) -> None:
    """Removes fulfillment places from a product.

    Args:
        product_id: The ID of the product from which fulfillment places are
          removed.
        project_id: The Google Cloud project ID.
        location_id: The location for the catalog. Retail API currently requires
          the 'global' location.
    """
    product = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"default_catalog/branches/default_branch/products/{product_id}"
    )
    place_ids = ["store1"]
    type = "pickup-in-store"

    client = retail_v2beta.ProductServiceClient()

    try:
        request = retail_v2beta.RemoveFulfillmentPlacesRequest(
            product=product,
            type_=type,
            place_ids=place_ids,
        )
        operation = client.remove_fulfillment_places(request=request)
        while not operation.done():
            time.sleep(1)

        if operation.operation.error.code != 0:
            raise google.api_core.exceptions.from_grpc_status(
                operation.operation.error.code,
                operation.operation.error.message,
            )

        print(f"Removed fulfillment places: {operation.operation.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the product exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RemoveFulfillmentPlaces request failed for product "
            f"{product_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_productservice_remove_fulfillment_places]