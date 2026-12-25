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

# [START vision_v1p2beta1_imageannotator_batch_annotate_images]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p2beta1

client = vision_v1p2beta1.ImageAnnotatorClient()


def batch_annotate_images() -> None:
    """Use the batch_annotate_images method

    Args:

    """
    requests = [
        vision_v1p2beta1.AnnotateImageRequest(
            image=vision_v1p2beta1.Image(
                content=(
                    b"\x89PNG\r\n\x1a\n\x00\x00\x00\rIHDR\x00\x00\x00\x01\x00\x00"
                    b"\x00\x01\x08\x06\x00\x00\x00\x1f\x15c4\x00\x00\x00\nIDATx"
                    b"\x9cc\x00\x01\x00\x00\x05\x00\x01\r\n-\xb4\x00\x00\x00\x00IEND"
                    b"\xaeB`\x82"
                )
            ),
            features=[
                vision_v1p2beta1.Feature(
                    type_=vision_v1p2beta1.Feature.Type.LABEL_DETECTION,
                    max_results=5,
                )
            ],
        )
    ]

    try:
        response = client.batch_annotate_images(requests=requests)
        for image_response in response.responses:
            print(f"Received {len(image_response.label_annotations)} label annotations.")
            for label in image_response.label_annotations:
                print(f"Label: {label.description}, Score: {label.score:.2f}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify the image format and request configuration: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: BatchAnnotateImages request failed: {e}", file=sys.stderr)
# [END vision_v1p2beta1_imageannotator_batch_annotate_images]