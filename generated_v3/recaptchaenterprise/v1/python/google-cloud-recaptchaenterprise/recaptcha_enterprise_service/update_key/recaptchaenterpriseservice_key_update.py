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

# [START recaptchaenterprise_v1_recaptchaenterpriseservice_key_update]
import sys

import google.api_core.exceptions
from google.cloud import recaptchaenterprise_v1
from google.protobuf import field_mask_pb2

client = recaptchaenterprise_v1.RecaptchaEnterpriseServiceClient()


def update_key(project_id: str, key_id: str) -> None:
    """Updates an existing reCAPTCHA key.

    Args:
        project_id: The Google Cloud project ID.
        key_id: The server-generated key ID of the reCAPTCHA key to update.
    """
    key = recaptchaenterprise_v1.Key(
        name=f"projects/{project_id}/keys/{key_id}",
        display_name="updated-sample-key",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = recaptchaenterprise_v1.UpdateKeyRequest(
        key=key,
        update_mask=update_mask,
    )

    try:
        response = client.update_key(request=request)
        print(f"Updated reCAPTCHA key: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the key exists and the key ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateKey request failed for key {key_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END recaptchaenterprise_v1_recaptchaenterpriseservice_key_update]