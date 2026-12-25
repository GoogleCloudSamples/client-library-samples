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

# [START datamigration_v1_datamigrationservice_convert_conversion_workspace]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1


def convert_conversion_workspace(
    project_id: str, location_id: str, conversion_workspace_id: str
) -> None:
    """Converts schema entities in a conversion workspace to target engine definitions.

    Args:
        project_id: The ID of the Google Cloud project containing the conversion
          workspace.
        location_id: The Google Cloud region where the conversion workspace is
          located.
        conversion_workspace_id: The caller-chosen ID of the conversion
          workspace to convert.
    """
    client = clouddms_v1.DataMigrationServiceClient()

    workspace_name = client.conversion_workspace_path(
        project_id, location_id, conversion_workspace_id
    )

    request = clouddms_v1.ConvertConversionWorkspaceRequest(
        name=workspace_name,
    )

    try:
        # Conversion is a long-running operation; wait for it to complete.
        operation = client.convert_conversion_workspace(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Workspace converted successfully: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to convert conversion workspace {conversion_workspace_id} "
            f"in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.RetryError as error:
        print(
            f"error: conversion operation timed out for workspace {conversion_workspace_id} "
            f"in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_convert_conversion_workspace]