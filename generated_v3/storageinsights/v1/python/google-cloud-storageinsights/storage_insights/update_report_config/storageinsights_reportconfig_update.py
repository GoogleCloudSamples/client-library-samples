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

# [START storageinsights_v1_storageinsights_reportconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import storageinsights_v1
from google.protobuf import field_mask_pb2

client = storageinsights_v1.StorageInsightsClient()


def update_report_config(
    project_id: str, location_id: str, report_config_id: str
) -> None:
    """Use the update_report_config method to update an existing report config.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region for the report config.
        report_config_id: The identifier of the report config to update.
    """
    report_config_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"reportConfigs/{report_config_id}"
    )

    report_config = storageinsights_v1.ReportConfig(
        name=report_config_name,
        display_name="Updated Report Config",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_report_config(
            report_config=report_config,
            update_mask=update_mask,
        )
        print(f"Updated report config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: UpdateReportConfig request failed for report config "
            f"{report_config_id} in location {location_id} and project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END storageinsights_v1_storageinsights_reportconfig_update]