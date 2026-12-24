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

# [START vision_v1p4beta1_productsearch_productsets_list]
import sys

from google.api_core import exceptions
from google.cloud import vision_v1p4beta1


def list_product_sets(project_id: str, location_id: str) -> None:
    """Lists the product sets in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region, such as 'us-west1'.
    """
    client = vision_v1p4beta1.ProductSearchClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_product_sets(parent=parent)
        has_product_sets = False
        for product_set in response:
            print(f"Product set name: {product_set.name}")
            print(f"Product set display name: {product_set.display_name}")
            has_product_sets = True

        if not has_product_sets:
            print(f"No product sets found in {parent}.")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProductSets request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vision_v1p4beta1_productsearch_productsets_list]