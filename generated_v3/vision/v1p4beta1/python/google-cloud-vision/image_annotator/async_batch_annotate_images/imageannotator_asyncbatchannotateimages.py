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

# [START vision_v1p4beta1_imageannotator_async_batch_annotate_images]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p4beta1

client = vision_v1p4beta1.ImageAnnotatorClient()


def async_batch_annotate_images(bucket_name: str) -> None:
    """Asynchronously annotates images and writes results to Cloud Storage."""
    destination = vision_v1p4beta1.GcsDestination(
        uri=f"gs://{bucket_name}/vision-results/"
    )
    output_config = vision_v1p4beta1.OutputConfig(gcs_destination=destination)

    image_source = vision_v1p4beta1.ImageSource(
        image_uri="gs://cloud-samples-data/vision/label/setagaya.jpeg"
    )
    image = vision_v1p4beta1.Image(source=image_source)
    feature = vision_v1p4beta1.Feature(
        type_=vision_v1p4beta1.Feature.Type.LABEL_DETECTION,
        max_results=5,
    )
    request = vision_v1p4beta1.AnnotateImageRequest(
        image=image,
        features=[feature],
    )
    requests = [request]

    try:
        operation = client.async_batch_annotate_images(
            requests=requests,
            output_config=output_config,
        )
        print(f"Operation started: {operation.operation.name}")

        # Wait for the long-running operation to complete
        response = operation.result(timeout=180)
        print(
            "Batch annotation complete. Output written to: "
            f"{response.output_config.gcs_destination.uri}"
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: async_batch_annotate_images failed for bucket_name={bucket_name}: {e}",
            file=sys.stderr,
        )
        raise


# [END vision_v1p4beta1_imageannotator_async_batch_annotate_images]