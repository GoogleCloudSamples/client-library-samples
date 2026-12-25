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

# [START dataform_v1beta1_dataform_commit_repository_changes]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def commit_repository_changes(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Use the commit_repository_changes method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the repository.
        repository_id: The Dataform repository ID.
    """
    commit_metadata = dataform_v1beta1.CommitMetadata(
        author=dataform_v1beta1.CommitAuthor(
            name="Example Author",
            email_address="author@example.com",
        ),
        commit_message="Add sample SQLX view definition",
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    file_operations = {
        "definitions/sample.sqlx": dataform_v1beta1.CommitRepositoryChangesRequest.FileOperation(
            write_file=dataform_v1beta1.CommitRepositoryChangesRequest.FileOperation.WriteFile(
                contents=b"config { type: 'view' }\nSELECT 1 AS sample_id\n"
            )
        )
    }

    request = dataform_v1beta1.CommitRepositoryChangesRequest(
        name=name,
        commit_metadata=commit_metadata,
        file_operations=file_operations,
    )

    try:
        client.commit_repository_changes(request=request)
        print(f"Committed repository changes to {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the repository exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CommitRepositoryChanges failed for repository {repository_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_commit_repository_changes]