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

# [START containeranalysis_v1_grafeas_note_delete]
import sys

from google.api_core import exceptions
from google.cloud.devtools import containeranalysis_v1
from grafeas import grafeas_v1


def delete_note(project_id: str, note_id: str) -> None:
    """Deletes an existing analysis note.

    Args:
        project_id: The Google Cloud project ID hosting the Note.
        note_id: The identifier of the Note to delete.
    """
    client: grafeas_v1.GrafeasClient = (
        containeranalysis_v1.ContainerAnalysisClient().get_grafeas_client()
    )
    name = f"projects/{project_id}/notes/{note_id}"

    try:
        client.delete_note(name=name)
        print(f"Deleted Note: {name}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete note {name} in project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_note_delete]