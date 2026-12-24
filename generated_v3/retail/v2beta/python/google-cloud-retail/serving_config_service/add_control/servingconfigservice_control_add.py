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

# [START retail_v2beta_servingconfigservice_add_control]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ServingConfigServiceClient()


def add_control(
    location_id: str,
    project_id: str,
    catalog_id: str,
    serving_config_id: str,
    control_id: str,
) -> None:
    """Adds a control to an existing serving configuration in the Retail API.

    Args:
        location_id: The Google Cloud location for the Retail service, typically
          'global'.
        project_id: The Google Cloud project ID.
        catalog_id: The ID of the Retail Catalog, typically 'default_catalog'.
        serving_config_id: The ID of the ServingConfig.
        control_id: The ID of the Control to add to the serving config.
    """
    serving_config = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/servingConfigs/{serving_config_id}"
    )

    request = retail_v2beta.AddControlRequest(
        serving_config=serving_config,
        control_id=control_id,
    )

    try:
        response = client.add_control(request=request)
        print(f"Added control to serving configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Verify that the serving configuration and control exist "
            f"and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            "Error: Verify that the control is not already associated with the "
            f"serving configuration: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: AddControl request failed for serving configuration "
            f"{serving_config_id} and control {control_id} in project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2beta_servingconfigservice_add_control]