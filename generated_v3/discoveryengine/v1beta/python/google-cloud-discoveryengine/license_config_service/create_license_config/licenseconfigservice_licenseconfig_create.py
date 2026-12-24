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

# [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]
import datetime
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.type import date_pb2


def create_license_config(
    project_id: str, location_id: str, license_config_id: str
) -> None:
    """Creates a license config in Discovery Engine.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region or 'global' (for example,
          'global').
        license_config_id: The ID to use for the license config (for example,
          'example-license-config-id').
    """
    client = discoveryengine_v1beta.LicenseConfigServiceClient()

    start_date = datetime.date.today() + datetime.timedelta(days=7)
    license_config = discoveryengine_v1beta.LicenseConfig(
        license_count=15,
        subscription_tier=discoveryengine_v1beta.SubscriptionTier.SUBSCRIPTION_TIER_NOTEBOOK_LM,
        start_date=date_pb2.Date(
            year=start_date.year, month=start_date.month, day=start_date.day
        ),
        subscription_term=discoveryengine_v1beta.SubscriptionTerm.SUBSCRIPTION_TERM_ONE_MONTH,
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.create_license_config(
            parent=parent,
            license_config=license_config,
            license_config_id=license_config_id,
        )
        print(f"Created license config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Specify a unique license config ID: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateLicenseConfig request failed for license config {license_config_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]