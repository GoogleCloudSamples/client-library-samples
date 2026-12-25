// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START securesourcemanager_v1_securesourcemanager_issuecomment_update]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateIssueComment updates an existing comment on an issue in Secure Source Manager.
func updateIssueComment(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, issueID string, issueCommentID string) error {
	issueComment := &securesourcemanagerpb.IssueComment{
		Name: fmt.Sprintf("projects/%s/locations/%s/repositories/%s/issues/%s/issueComments/%s", projectID, locationID, repositoryID, issueID, issueCommentID),
		Body: "Updated comment text.",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"body"},
	}

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.UpdateIssueCommentRequest{
		IssueComment: issueComment,
		UpdateMask:   updateMask,
	}

	op, err := client.UpdateIssueComment(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateIssueComment failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated issue comment: %s\n", resp.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_issuecomment_update]
