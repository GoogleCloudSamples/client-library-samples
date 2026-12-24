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

# [START vision_v1p3beta1_productsearch_referenceimages_list]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p3beta1


def list_reference_images(project_id: str, location_id: str, product_id: str) -> None:
    """Lists reference images for a product in Google Cloud Vision Product Search.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID, such as 'us-central1' or 'global'.
        product_id: The ID of the product containing the reference images.
    """
    client = vision_v1p3beta1.ProductSearchClient()
    parent = f"projects/{project_id}/locations/{location_id}/products/{product_id}"

    try:
        response = client.list_reference_images(parent=parent)
        has_images = False
        for image in response:
            has_images = True
            print(f"Reference image name: {image.name}")
            print(f"Reference image URI: {image.uri}")
            if image.bounding_polys:
                print(f"Bounding polygons count: {len(image.bounding_polys)}")
        if not has_images:
            print(f"No reference images found for product: {product_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the product exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListReferenceImages request failed for product {product_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vision_v1p3beta1_productsearch_referenceimages_list]