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

# [START livestream_v1_livestreamservice_asset_create]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1


def create_asset(project_id: str, location_id: str, asset_id: str) -> None:
    """Creates an image asset in the Google Cloud Livestream service.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        asset_id: The user-defined ID for the asset to create (for example, 'example-asset-id').
    """
    client = live_stream_v1.LivestreamServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    asset = live_stream_v1.Asset(
        image=live_stream_v1.Asset.ImageAsset(
            uri="gs://cloud-samples-data/generative-ai/image/a-man-and-a-dog.png"
        )
    )

    try:
        operation = client.create_asset(
            parent=parent,
            asset=asset,
            asset_id=asset_id,
        )
        response = operation.result()
        print(f"Asset ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create asset {asset_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END livestream_v1_livestreamservice_asset_create]