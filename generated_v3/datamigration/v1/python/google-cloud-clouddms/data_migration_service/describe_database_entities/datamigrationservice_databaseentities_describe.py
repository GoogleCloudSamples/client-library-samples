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

# [START datamigration_v1_datamigrationservice_describe_database_entities]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def describe_database_entities(
    project_id: str, location_id: str, conversion_workspace_id: str
) -> None:
    """Describes database entities in a conversion workspace.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the conversion workspace is
          located (for example, 'us-central1').
        conversion_workspace_id: The ID of the conversion workspace (for example,
          'example-conversion-workspace-id').
    """
    tree = clouddms_v1.DescribeDatabaseEntitiesRequest.DBTreeType.SOURCE_TREE
    conversion_workspace = (
        f"projects/{project_id}/locations/{location_id}/conversionWorkspaces/{conversion_workspace_id}"
    )

    request = clouddms_v1.DescribeDatabaseEntitiesRequest(
        conversion_workspace=conversion_workspace,
        tree=tree,
    )

    try:
        response = client.describe_database_entities(request=request)
        entities = list(response)
        print(
            f"Described {len(entities)} database entities in conversion workspace: "
            f"{conversion_workspace_id}"
        )
        for entity in entities:
            print(f"Entity: {entity.short_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to describe database entities for project_id={project_id}, "
            f"location_id={location_id}, conversion_workspace_id={conversion_workspace_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END datamigration_v1_datamigrationservice_describe_database_entities]