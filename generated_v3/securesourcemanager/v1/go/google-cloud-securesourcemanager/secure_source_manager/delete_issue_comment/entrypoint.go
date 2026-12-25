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

import (
	"context"
	"log"
	"os"
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 1 {
		locationID = os.Args[1]
	}
	locationID = strings.Trim(locationID, "\"'")
	repositoryID := os.Getenv("REPOSITORY_ID")
	if repositoryID == "" && len(os.Args) > 2 {
		repositoryID = os.Args[2]
	}
	repositoryID = strings.Trim(repositoryID, "\"'")
	issueID := os.Getenv("ISSUE_ID")
	if issueID == "" && len(os.Args) > 3 {
		issueID = os.Args[3]
	}
	issueID = strings.Trim(issueID, "\"'")
	issueCommentID := os.Getenv("ISSUE_COMMENT_ID")
	if issueCommentID == "" && len(os.Args) > 4 {
		issueCommentID = os.Args[4]
	}
	issueCommentID = strings.Trim(issueCommentID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 5 {
		projectID = os.Args[5]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := deleteIssueComment(ctx, w, locationID, repositoryID, issueID, issueCommentID, projectID); err != nil {
		log.Fatalf("deleteIssueComment failed: %v", err)
	}
}
