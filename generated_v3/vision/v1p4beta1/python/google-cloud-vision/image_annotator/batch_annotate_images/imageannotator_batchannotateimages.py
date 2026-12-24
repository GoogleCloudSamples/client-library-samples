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

# [START vision_v1p4beta1_imageannotator_batch_annotate_images]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p4beta1

client = vision_v1p4beta1.ImageAnnotatorClient()


def batch_annotate_images() -> None:
    """Annotate a batch of images using label detection."""
    # A minimal 1x1 PNG image byte payload
    image_content = (
        b"\x89PNG\r\n\x1a\n\x00\x00\x00\rIHDR\x00\x00\x00\x01\x00\x00\x00\x01"
        b"\x08\x06\x00\x00\x00\x1f\x15c4\x00\x00\x00\nIDATx\x9cc\x00\x01\x00"
        b"\x00\x05\x00\x01\r\n-\xb4\x00\x00\x00\x00IEND\xaeB`\x82"
    )

    image = vision_v1p4beta1.Image(content=image_content)
    features = [
        vision_v1p4beta1.Feature(type_=vision_v1p4beta1.Feature.Type.LABEL_DETECTION)
    ]
    request = vision_v1p4beta1.AnnotateImageRequest(image=image, features=features)
    requests = [request]

    try:
        response = client.batch_annotate_images(requests=requests)
        for image_response in response.responses:
            print(f"Detected {len(image_response.label_annotations)} labels.")
            for label in image_response.label_annotations:
                print(f"Label: {label.description}, Score: {label.score}")
    except google.api_core.exceptions.GoogleAPIError as e:
        print(f"Error: BatchAnnotateImages request failed: {e}", file=sys.stderr)
# [END vision_v1p4beta1_imageannotator_batch_annotate_images]