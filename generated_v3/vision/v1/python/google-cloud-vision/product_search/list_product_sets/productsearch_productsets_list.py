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

# [START vision_v1_productsearch_productsets_list]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1


def list_product_sets(project_id: str, location_id: str) -> None:
    """List product sets in a location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-west1').
    """
    client = vision_v1.ProductSearchClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_product_sets(parent=parent)
        found_product_sets = False
        for product_set in response:
            found_product_sets = True
            print(f"Product set name: {product_set.name}")
            print(f"Product set display name: {product_set.display_name}")

        if not found_product_sets:
            print(f"No product sets found in {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProductSets request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END vision_v1_productsearch_productsets_list]