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

# [START speech_v2_speech_config_update]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import speech_v2
from google.protobuf import field_mask_pb2


def update_config(project_id: str, location_id: str, kms_key_name: str) -> None:
    """Updates the project-level Speech configuration.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        kms_key_name: The Cloud KMS CryptoKey resource name to use for default encryption at rest.
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-speech.googleapis.com")
        if location_id != "global"
        else None
    )
    client = speech_v2.SpeechClient(client_options=client_options)

    config = speech_v2.Config(
        name=f"projects/{project_id}/locations/{location_id}/config",
        kms_key_name=kms_key_name,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["kms_key_name"])

    try:
        response = client.update_config(config=config, update_mask=update_mask)
        print(f"Updated configuration: {response.name}")
        print(f"KMS key name: {response.kms_key_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project, location, and KMS key exist and that the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateConfig request failed for config projects/{project_id}/locations/{location_id}/config in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v2_speech_config_update]