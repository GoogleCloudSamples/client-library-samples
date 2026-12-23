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

# [START vision_v1p4beta1_productsearch_productset_delete]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p4beta1

client = vision_v1p4beta1.ProductSearchClient()


def delete_product_set(project_id: str, location_id: str, product_set_id: str) -> None:
    """Deletes a ProductSet.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the ProductSet is located (such as 'us-west1').
        product_set_id: The ID of the ProductSet to delete.
    """
    name = client.product_set_path(project_id, location_id, product_set_id)

    try:
        client.delete_product_set(name=name)
        print(f"Deleted product set: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteProductSet request failed for product set {product_set_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vision_v1p4beta1_productsearch_productset_delete]