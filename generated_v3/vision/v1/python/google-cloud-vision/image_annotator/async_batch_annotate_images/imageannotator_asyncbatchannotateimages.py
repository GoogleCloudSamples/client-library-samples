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

# [START vision_v1_imageannotator_async_batch_annotate_images]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1

client = vision_v1.ImageAnnotatorClient()


def async_batch_annotate_images(bucket_name: str) -> None:
    """Annotates a batch of images stored in Cloud Storage asynchronously."""
    # Construct requests for batch processing using Cloud Storage URIs
    requests = [
        vision_v1.AnnotateImageRequest(
            image=vision_v1.Image(
                source=vision_v1.ImageSource(
                    image_uri=f"gs://{bucket_name}/input/image.png"
                )
            ),
            features=[
                vision_v1.Feature(type_=vision_v1.Feature.Type.LABEL_DETECTION)
            ],
        )
    ]
    # Set the Cloud Storage destination prefix for result files
    output_config = vision_v1.OutputConfig(
        gcs_destination=vision_v1.GcsDestination(
            uri=f"gs://{bucket_name}/output/"
        ),
        batch_size=2,
    )

    try:
        operation = client.async_batch_annotate_images(
            requests=requests,
            output_config=output_config,
        )
        print("Waiting for operation to complete...")
        operation.result(timeout=180)
        print(f"Output written to: {output_config.gcs_destination.uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: AsyncBatchAnnotateImages failed for bucket '{bucket_name}': {e}",
            file=sys.stderr,
        )
        raise


# [END vision_v1_imageannotator_async_batch_annotate_images]