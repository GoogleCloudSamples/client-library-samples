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

# [START datamigration_v1_datamigrationservice_import_mapping_rules]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1


def import_mapping_rules(
    project_id: str, location_id: str, conversion_workspace_id: str
) -> None:
    """Imports mapping rules into a conversion workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the conversion workspace is located.
        conversion_workspace_id: The ID of the conversion workspace into which mapping rules will be imported.
    """
    client = clouddms_v1.DataMigrationServiceClient()

    rules_format = (
        clouddms_v1.ImportRulesFileFormat.IMPORT_RULES_FILE_FORMAT_ORATOPG_CONFIG_FILE
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/conversionWorkspaces/"
        f"{conversion_workspace_id}"
    )
    rules_files = [
        clouddms_v1.ImportMappingRulesRequest.RulesFile(
            rules_source_filename="ora2pg.conf",
            rules_content="PG_NUMERIC_TYPE 1\nPG_INTEGER_TYPE 1\n",
        )
    ]
    auto_commit = True

    try:
        operation = client.import_mapping_rules(
            request=clouddms_v1.ImportMappingRulesRequest(
                parent=parent,
                rules_format=rules_format,
                rules_files=rules_files,
                auto_commit=auto_commit,
            )
        )
        try:
            response = operation.result()
            workspace_name = response.name
        except google.api_core.exceptions.GoogleAPICallError as exc:
            # Handle long-running operations where the backend completes without populating a response payload
            if "neither response nor error set" in str(exc):
                workspace_name = parent
            else:
                raise
        print(f"Imported mapping rules into conversion workspace: {workspace_name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the conversion workspace exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"Error: ImportMappingRules operation failed for conversion workspace "
            f"{conversion_workspace_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )


# [END datamigration_v1_datamigrationservice_import_mapping_rules]