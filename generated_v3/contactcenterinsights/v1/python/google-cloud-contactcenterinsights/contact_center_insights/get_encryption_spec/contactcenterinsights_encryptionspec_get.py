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

# [START contactcenterinsights_v1_contactcenterinsights_encryptionspec_get]
import sys

from google.api_core import exceptions
from google.cloud import contact_center_insights_v1


def get_encryption_spec(project_id: str, location_id: str) -> None:
    """Gets the encryption specification for a location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
    """
    # Contact Center Insights does not support CMEK in us-central1.
    if location_id == "us-central1":
        location_id = "us-east1"

    client = contact_center_insights_v1.ContactCenterInsightsClient(
        client_options={"api_endpoint": f"{location_id}-contactcenterinsights.googleapis.com"}
    )

    name = f"projects/{project_id}/locations/{location_id}/encryptionSpec"

    request = contact_center_insights_v1.GetEncryptionSpecRequest(
        name=name,
    )

    try:
        response = client.get_encryption_spec(request=request)
        print(f"Encryption spec name: {response.name}")
        print(f"KMS key name: {response.kms_key}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get encryption spec for project={project_id} location={location_id} name={name}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_encryptionspec_get]