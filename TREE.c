#include <stdio.h>
#include <stdlib.h>

// Define a structure for a tree node
struct Node {
    int data;
    struct Node* left;
    struct Node* right;
};

// Function to create a new node
struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    if (newNode == NULL) {
        printf("Memory allocation failed!\n");
        exit(1);
    }
    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;
    return newNode;
}

// Function to print the tree in a visual, indented format
void printTree(struct Node* root, int level) {
    if (root == NULL) {
        return;
    }

    // Process right child first for a more natural visual representation
    printTree(root->right, level + 1);

    // Print current node with indentation
    for (int i = 0; i < level; i++) {
        printf("    "); // 4 spaces for indentation
    }
    printf("%d\n", root->data);

    // Process left child
    printTree(root->left, level + 1);
}

int main() {
    // Create a sample binary tree
    struct Node* root = createNode(1);
    root->left = createNode(2);
    root->right = createNode(3);
    root->left->left = createNode(4);
    root->left->right = createNode(5);
    root->right->left = createNode(6);
    root->right->right = createNode(7);

    printf("Visual representation of the tree:\n");
    printTree(root, 0);

    // Free allocated memory (important for dynamic data structures)
    // (A more robust free function for the entire tree would be needed in a real application)
    free(root->left->left);
    free(root->left->right);
    free(root->right->left);
    free(root->right->right);
    free(root->left);
    free(root->right);
    free(root);

    return 0;
}